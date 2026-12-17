package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BookmarkAdd: ImageVector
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
            ) {
                moveTo(21f, 6f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(1f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                close()
                moveToRelative(-2f, 13.48f)
                curveToRelative(0f, 0.72f, -0.73f, 1.2f, -1.39f, 0.92f)
                lineTo(12f, 18f)
                lineToRelative(-5.61f, 2.4f)
                arcTo(0.994f, 0.994f, 0f, false, true, 5f, 19.48f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(7f)
                arcToRelative(5.002f, 5.002f, 0f, false, false, 5f, 7.9f)
                verticalLineToRelative(8.58f)
                close()
            }
        }.build()
        return _BookmarkAdd!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkAdd: ImageVector? = null
