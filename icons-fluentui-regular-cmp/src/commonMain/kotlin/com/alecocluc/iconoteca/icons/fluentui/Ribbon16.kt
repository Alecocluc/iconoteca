package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Ribbon16: ImageVector
    get() {
        if (_Ribbon16 != null) {
            return _Ribbon16!!
        }
        _Ribbon16 = ImageVector.Builder(
            name = "Ribbon16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(5f, 5f, 0f, false, false, -3f, 9f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, 0.43f)
                lineTo(8f, 13.58f)
                lineToRelative(2.24f, 1.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, -0.43f)
                verticalLineTo(10f)
                arcToRelative(5f, 5f, 0f, false, false, -3f, -9f)
                close()
                moveTo(4f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(6f, 4.58f)
                verticalLineToRelative(3.04f)
                lineToRelative(-1.74f, -1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.52f, 0f)
                lineTo(6f, 13.62f)
                verticalLineToRelative(-3.04f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, 4f, 0f)
                close()
            }
        }.build()
        return _Ribbon16!!
    }

@Suppress("ObjectPropertyName")
private var _Ribbon16: ImageVector? = null
