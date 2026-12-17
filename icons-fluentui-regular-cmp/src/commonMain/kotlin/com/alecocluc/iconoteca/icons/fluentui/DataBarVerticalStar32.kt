package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataBarVerticalStar32: ImageVector
    get() {
        if (_DataBarVerticalStar32 != null) {
            return _DataBarVerticalStar32!!
        }
        _DataBarVerticalStar32 = ImageVector.Builder(
            name = "DataBarVerticalStar32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 15.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveTo(6.5f, 15f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 15f)
                close()
                moveToRelative(9f, -6f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(2.44f)
                curveToRelative(-0.73f, 0.36f, -1.4f, 0.82f, -2f, 1.35f)
                verticalLineTo(12.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.6f, 0.36f, 1.12f, 0.87f, 1.36f)
                arcToRelative(9f, 9f, 0f, false, false, 1.36f, 2.06f)
                arcTo(3.5f, 3.5f, 0f, false, true, 12f, 25.5f)
                verticalLineToRelative(-13f)
                arcTo(3.5f, 3.5f, 0f, false, true, 15.5f, 9f)
                close()
                moveToRelative(8.21f, 9.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-0.94f, 2.83f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.43f, 1.36f)
                lineToRelative(2.4f, 1.7f)
                lineToRelative(-0.92f, 2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.14f, 0.84f)
                lineTo(23f, 25.93f)
                lineToRelative(2.46f, 1.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.14f, -0.84f)
                lineToRelative(-0.93f, -2.8f)
                lineToRelative(2.41f, -1.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.43f, -1.36f)
                horizontalLineToRelative(-3f)
                lineToRelative(-0.94f, -2.83f)
                close()
                moveTo(6.5f, 17f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(18f, -14f)
                arcTo(3.5f, 3.5f, 0f, false, true, 28f, 6.5f)
                verticalLineToRelative(9.02f)
                arcToRelative(8.97f, 8.97f, 0f, false, false, -2f, -1f)
                verticalLineTo(6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineTo(14f)
                curveToRelative(-0.69f, 0f, -1.36f, 0.08f, -2f, 0.23f)
                verticalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 24.5f, 3f)
                close()
            }
        }.build()
        return _DataBarVerticalStar32!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalStar32: ImageVector? = null
