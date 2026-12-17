package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier1x20: ImageVector
    get() {
        if (_Multiplier1x20 != null) {
            return _Multiplier1x20!!
        }
        _Multiplier1x20 = ImageVector.Builder(
            name = "Multiplier1x20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.39f, -0.4f)
                lineToRelative(-0.04f, 0.08f)
                arcToRelative(5.3f, 5.3f, 0f, false, true, -0.58f, 0.8f)
                arcToRelative(4.8f, 4.8f, 0f, false, true, -1.13f, 0.88f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.78f, 1.28f)
                curveToRelative(0.34f, -0.2f, 0.62f, -0.4f, 0.86f, -0.58f)
                verticalLineToRelative(4.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(2.78f, 3.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.72f, 0.72f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(0.72f, -0.72f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-0.72f, -0.72f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-0.72f, 0.72f)
                lineToRelative(-0.72f, -0.72f)
                close()
            }
        }.build()
        return _Multiplier1x20!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier1x20: ImageVector? = null
