package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Apps32: ImageVector
    get() {
        if (_Apps32 != null) {
            return _Apps32!!
        }
        _Apps32 = ImageVector.Builder(
            name = "Apps32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.8f, 2.95f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -4.59f, 0f)
                lineTo(17f, 6.17f)
                arcTo(3.25f, 3.25f, 0f, false, false, 13.75f, 3f)
                horizontalLineToRelative(-7.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(19.5f)
                curveTo(3f, 27.55f, 4.46f, 29f, 6.25f, 29f)
                horizontalLineToRelative(19.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1.76f, -1.4f, -3.2f, -3.16f, -3.25f)
                lineToRelative(3.21f, -3.2f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -4.6f)
                lineToRelative(-4.24f, -4.25f)
                close()
                moveTo(19.19f, 15f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2.18f)
                lineTo(19.18f, 15f)
                close()
                moveToRelative(2.45f, -10.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(4.25f, 4.24f)
                curveToRelative(0.48f, 0.49f, 0.48f, 1.28f, 0f, 1.77f)
                lineToRelative(-4.25f, 4.24f)
                curveToRelative(-0.48f, 0.49f, -1.28f, 0.49f, -1.76f, 0f)
                lineToRelative(-4.25f, -4.24f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.77f)
                lineToRelative(4.25f, -4.24f)
                close()
                moveTo(15f, 6.25f)
                verticalLineTo(15f)
                horizontalLineTo(5f)
                verticalLineTo(6.25f)
                curveTo(5f, 5.56f, 5.56f, 5f, 6.25f, 5f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                close()
                moveTo(5f, 25.75f)
                verticalLineTo(17f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(10f)
                horizontalLineTo(6.25f)
                curveTo(5.56f, 27f, 5f, 26.44f, 5f, 25.75f)
                close()
                moveTo(17f, 17f)
                horizontalLineToRelative(8.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(17f)
                verticalLineTo(17f)
                close()
            }
        }.build()
        return _Apps32!!
    }

@Suppress("ObjectPropertyName")
private var _Apps32: ImageVector? = null
