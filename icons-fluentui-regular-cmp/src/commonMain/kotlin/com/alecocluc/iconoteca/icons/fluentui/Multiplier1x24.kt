package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier1x24: ImageVector
    get() {
        if (_Multiplier1x24 != null) {
            return _Multiplier1x24!!
        }
        _Multiplier1x24 = ImageVector.Builder(
            name = "Multiplier1x24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.39f, -0.4f)
                verticalLineToRelative(0.01f)
                arcToRelative(3.07f, 3.07f, 0f, false, true, -0.15f, 0.22f)
                arcToRelative(6.88f, 6.88f, 0f, false, true, -2.1f, 2.03f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.78f, 1.28f)
                curveToRelative(0.52f, -0.31f, 0.98f, -0.69f, 1.36f, -1.06f)
                verticalLineToRelative(6.42f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-8.5f)
                close()
                moveToRelative(3.28f, 4.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(1.22f, 1.22f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1.22f, -1.22f)
                lineToRelative(1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-1.22f, -1.22f)
                lineToRelative(1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1.22f, 1.22f)
                lineToRelative(-1.22f, -1.22f)
                close()
            }
        }.build()
        return _Multiplier1x24!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier1x24: ImageVector? = null
