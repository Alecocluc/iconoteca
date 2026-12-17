package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Funnel: ImageVector
    get() {
        if (_Funnel != null) {
            return _Funnel!!
        }
        _Funnel = ImageVector.Builder(
            name = "Funnel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.81f, 66.76f)
                lineToRelative(-0.08f, 0.09f)
                lineTo(160f, 139.17f)
                verticalLineToRelative(55.49f)
                arcTo(16f, 16f, 0f, false, true, 152.87f, 208f)
                lineToRelative(-32f, 21.34f)
                arcTo(16f, 16f, 0f, false, true, 96f, 216f)
                verticalLineTo(139.17f)
                lineTo(28.27f, 66.85f)
                lineToRelative(-0.08f, -0.09f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, 11.84f, 26.76f)
                close()
            }
        }.build()
        return _Funnel!!
    }

@Suppress("ObjectPropertyName")
private var _Funnel: ImageVector? = null
