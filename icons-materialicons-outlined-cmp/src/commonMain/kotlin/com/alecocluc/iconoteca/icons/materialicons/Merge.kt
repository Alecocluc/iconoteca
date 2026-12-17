package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Merge: ImageVector
    get() {
        if (_Merge != null) {
            return _Merge!!
        }
        _Merge = ImageVector.Builder(
            name = "Merge",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.41f, 21f)
                lineTo(5f, 19.59f)
                lineToRelative(4.83f, -4.83f)
                curveToRelative(0.75f, -0.75f, 1.17f, -1.77f, 1.17f, -2.83f)
                verticalLineToRelative(-5.1f)
                lineTo(9.41f, 8.41f)
                lineTo(8f, 7f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(13f, 6.83f)
                verticalLineToRelative(5.1f)
                curveToRelative(0f, 1.06f, 0.42f, 2.08f, 1.17f, 2.83f)
                lineTo(19f, 19.59f)
                lineTo(17.59f, 21f)
                lineTo(12f, 15.41f)
                lineTo(6.41f, 21f)
                close()
            }
        }.build()
        return _Merge!!
    }

@Suppress("ObjectPropertyName")
private var _Merge: ImageVector? = null
