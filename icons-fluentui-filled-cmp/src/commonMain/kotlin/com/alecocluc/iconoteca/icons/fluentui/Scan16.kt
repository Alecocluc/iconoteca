package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Scan16: ImageVector
    get() {
        if (_Scan16 != null) {
            return _Scan16!!
        }
        _Scan16 = ImageVector.Builder(
            name = "Scan16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.94f, 4.7f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 2.77f, -1.2f)
                lineToRelative(-1.73f, 3f)
                lineToRelative(-1.04f, -1.8f)
                close()
                moveTo(3.96f, 6f)
                lineTo(5.7f, 9f)
                horizontalLineTo(3.61f)
                arcToRelative(4.51f, 4.51f, 0f, false, true, 0.35f, -3f)
                close()
                moveToRelative(3.17f, 2.5f)
                verticalLineToRelative(-0.01f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -0.99f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(1f, 1f, 0f, false, true, 1.73f, 0.01f)
                verticalLineToRelative(0.01f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 0.99f)
                lineToRelative(-0.01f, 0.01f)
                arcToRelative(1f, 1f, 0f, false, true, -1.73f, -0.01f)
                close()
                moveToRelative(1.16f, -3f)
                lineToRelative(1.04f, -1.8f)
                curveToRelative(1f, 0.3f, 1.84f, 0.95f, 2.41f, 1.8f)
                horizontalLineTo(8.3f)
                close()
                moveTo(10.3f, 7f)
                horizontalLineToRelative(2.08f)
                arcToRelative(4.51f, 4.51f, 0f, false, true, -0.35f, 3f)
                lineTo(10.3f, 7f)
                close()
                moveToRelative(-0.29f, 2.5f)
                lineToRelative(1.04f, 1.8f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, -2.77f, 1.2f)
                lineToRelative(1.73f, -3f)
                close()
                moveToRelative(-2.3f, 1f)
                lineToRelative(-1.05f, 1.8f)
                curveToRelative(-1f, -0.3f, -1.84f, -0.95f, -2.41f, -1.8f)
                horizontalLineTo(7.7f)
                close()
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
            }
        }.build()
        return _Scan16!!
    }

@Suppress("ObjectPropertyName")
private var _Scan16: ImageVector? = null
