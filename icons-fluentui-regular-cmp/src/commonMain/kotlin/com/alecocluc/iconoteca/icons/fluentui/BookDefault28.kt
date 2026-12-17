package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookDefault28: ImageVector
    get() {
        if (_BookDefault28 != null) {
            return _BookDefault28!!
        }
        _BookDefault28 = ImageVector.Builder(
            name = "BookDefault28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 2.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.5f, 5.75f)
                verticalLineToRelative(16.5f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-15f)
                curveToRelative(-0.88f, 0f, -1.61f, -0.65f, -1.73f, -1.5f)
                horizontalLineToRelative(16.73f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-16f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(7.75f)
                close()
                moveTo(22f, 21f)
                horizontalLineTo(6f)
                verticalLineTo(5.75f)
                curveTo(6f, 4.78f, 6.78f, 4f, 7.75f, 4f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(21f)
                close()
                moveTo(9.25f, 6f)
                curveTo(8.56f, 6f, 8f, 6.56f, 8f, 7.25f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-2f)
                curveTo(20f, 6.56f, 19.44f, 6f, 18.75f, 6f)
                horizontalLineToRelative(-9.5f)
                close()
                moveToRelative(0.25f, 3f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(9f)
                verticalLineTo(9f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _BookDefault28!!
    }

@Suppress("ObjectPropertyName")
private var _BookDefault28: ImageVector? = null
