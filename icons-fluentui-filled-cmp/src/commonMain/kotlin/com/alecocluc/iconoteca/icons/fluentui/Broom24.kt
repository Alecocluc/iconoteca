package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Broom24: ImageVector
    get() {
        if (_Broom24 != null) {
            return _Broom24!!
        }
        _Broom24 = ImageVector.Builder(
            name = "Broom24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.45f, 1.92f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(16.14f, 9.3f)
                arcToRelative(6.81f, 6.81f, 0f, false, false, -1.07f, -1.06f)
                lineToRelative(6.32f, -6.32f)
                curveToRelative(0.3f, -0.29f, 0.77f, -0.29f, 1.06f, 0f)
                close()
                moveToRelative(-7.42f, 7.43f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -8.13f, 0f)
                lineToRelative(-0.25f, 0.24f)
                lineToRelative(8.13f, 8.13f)
                lineToRelative(0.25f, -0.24f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 0f, -8.13f)
                close()
                moveTo(1.88f, 12.97f)
                lineToRelative(3.62f, -2.41f)
                lineToRelative(8.32f, 8.32f)
                lineToRelative(-2.41f, 3.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.15f, 0.12f)
                lineToRelative(-8.49f, -8.49f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.11f, -1.15f)
                close()
            }
        }.build()
        return _Broom24!!
    }

@Suppress("ObjectPropertyName")
private var _Broom24: ImageVector? = null
