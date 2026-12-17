package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.BookmarkAdd: ImageVector
    get() {
        if (_BookmarkAdd != null) {
            return _BookmarkAdd!!
        }
        _BookmarkAdd = ImageVector.Builder(
            name = "BookmarkAdd",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(17f, 17.97f)
                verticalLineTo(10.9f)
                arcTo(5f, 5f, 0f, false, true, 13f, 6f)
                curveToRelative(0f, -0.34f, 0.03f, -0.68f, 0.1f, -1f)
                horizontalLineTo(7f)
                verticalLineToRelative(12.97f)
                lineToRelative(5f, -2.14f)
                lineToRelative(5f, 2.14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-4f, 10.97f)
                lineToRelative(-5f, -2.14f)
                lineToRelative(-5f, 2.14f)
                verticalLineTo(5f)
                horizontalLineToRelative(6.1f)
                curveToRelative(0.15f, -0.74f, 0.46f, -1.42f, 0.9f, -2f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                lineToRelative(7f, -3f)
                lineToRelative(7f, 3f)
                verticalLineTo(10.9f)
                curveToRelative(-0.32f, 0.07f, -0.66f, 0.1f, -1f, 0.1f)
                curveToRelative(-0.34f, 0f, -0.68f, -0.03f, -1f, -0.1f)
                verticalLineToRelative(7.07f)
                close()
            }
        }.build()
        return _BookmarkAdd!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkAdd: ImageVector? = null
