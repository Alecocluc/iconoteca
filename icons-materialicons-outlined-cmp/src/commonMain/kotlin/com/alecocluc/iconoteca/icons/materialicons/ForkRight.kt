package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ForkRight: ImageVector
    get() {
        if (_ForkRight != null) {
            return _ForkRight!!
        }
        _ForkRight = ImageVector.Builder(
            name = "ForkRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.59f, 15.59f)
                lineTo(16f, 17f)
                lineToRelative(4f, -4f)
                lineToRelative(-4f, -4f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(16.17f, 12f)
                curveToRelative(-1.51f, -0.33f, -3.73f, 0.08f, -5.17f, 1.36f)
                verticalLineTo(6.83f)
                lineToRelative(1.59f, 1.59f)
                lineTo(14f, 7f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                lineToRelative(1.41f, 1.41f)
                lineTo(9f, 6.83f)
                verticalLineTo(21f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                curveToRelative(0.73f, -2.58f, 3.07f, -3.47f, 5.17f, -3f)
                lineToRelative(-1.58f, 1.59f)
                close()
            }
        }.build()
        return _ForkRight!!
    }

@Suppress("ObjectPropertyName")
private var _ForkRight: ImageVector? = null
