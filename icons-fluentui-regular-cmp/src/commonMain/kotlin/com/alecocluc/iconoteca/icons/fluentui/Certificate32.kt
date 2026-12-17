package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Certificate32: ImageVector
    get() {
        if (_Certificate32 != null) {
            return _Certificate32!!
        }
        _Certificate32 = ImageVector.Builder(
            name = "Certificate32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(21.5f)
                curveTo(28.55f, 4f, 30f, 5.46f, 30f, 7.25f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(13.5f)
                verticalLineToRelative(-1.9f)
                lineToRelative(0.06f, -0.1f)
                horizontalLineToRelative(13.19f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(7.25f)
                curveTo(28f, 6.56f, 27.44f, 6f, 26.75f, 6f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 6f, 4f, 6.56f, 4f, 7.25f)
                verticalLineToRelative(6.19f)
                arcToRelative(7.03f, 7.03f, 0f, false, false, -2f, 1.73f)
                verticalLineTo(7.25f)
                close()
                moveTo(13f, 19.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-1f, 5.36f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -9f, 0f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, false, false, 1.53f, 0.85f)
                lineTo(7.5f, 28f)
                lineToRelative(2.97f, 1.85f)
                arcTo(1f, 1f, 0f, false, false, 12f, 29f)
                verticalLineToRelative(-4.14f)
                close()
                moveTo(8f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(9f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _Certificate32!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate32: ImageVector? = null
