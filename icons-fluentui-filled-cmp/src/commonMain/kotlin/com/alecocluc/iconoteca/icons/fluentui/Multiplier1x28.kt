package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier1x28: ImageVector
    get() {
        if (_Multiplier1x28 != null) {
            return _Multiplier1x28!!
        }
        _Multiplier1x28 = ImageVector.Builder(
            name = "Multiplier1x28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.86f, -0.52f)
                verticalLineToRelative(0.01f)
                arcToRelative(2.97f, 2.97f, 0f, false, true, -0.17f, 0.25f)
                arcToRelative(8.13f, 8.13f, 0f, false, true, -2.49f, 2.4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.03f, 1.72f)
                arcTo(9.18f, 9.18f, 0f, false, false, 10f, 11.73f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9f)
                close()
                moveToRelative(3.7f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(1.29f, 1.3f)
                lineToRelative(-1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineTo(17f, 18.42f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineTo(18.42f, 17f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineTo(17f, 15.58f)
                lineToRelative(-1.3f, -1.3f)
                close()
            }
        }.build()
        return _Multiplier1x28!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier1x28: ImageVector? = null
