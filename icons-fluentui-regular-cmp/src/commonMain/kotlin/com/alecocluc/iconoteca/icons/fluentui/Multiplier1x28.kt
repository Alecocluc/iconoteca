package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier1x28: ImageVector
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
                moveTo(11.5f, 8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.37f, -0.42f)
                lineToRelative(-0.19f, 0.28f)
                curveToRelative(-0.5f, 0.75f, -1.05f, 1.58f, -2.58f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.78f, 1.28f)
                curveToRelative(0.81f, -0.49f, 1.4f, -0.97f, 1.86f, -1.43f)
                verticalLineToRelative(8.29f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineTo(8.75f)
                close()
                moveToRelative(3.78f, 5.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(15.94f, 17f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineTo(17f, 18.06f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(18.06f, 17f)
                lineToRelative(1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(17f, 15.94f)
                lineToRelative(-1.72f, -1.72f)
                close()
            }
        }.build()
        return _Multiplier1x28!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier1x28: ImageVector? = null
