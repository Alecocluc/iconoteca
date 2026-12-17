package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Power: ImageVector
    get() {
        if (_Power != null) {
            return _Power!!
        }
        _Power = ImageVector.Builder(
            name = "Power",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116f, 128f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(66.55f, -82f)
                arcToRelative(12f, 12f, 0f, false, false, -13.1f, 20.1f)
                curveTo(191.41f, 80.37f, 204f, 103f, 204f, 128f)
                arcToRelative(76f, 76f, 0f, false, true, -152f, 0f)
                curveToRelative(0f, -25f, 12.59f, -47.63f, 34.55f, -61.95f)
                arcTo(12f, 12f, 0f, false, false, 73.45f, 46f)
                curveTo(44.56f, 64.78f, 28f, 94.69f, 28f, 128f)
                arcToRelative(100f, 100f, 0f, false, false, 200f, 0f)
                curveTo(228f, 94.69f, 211.44f, 64.78f, 182.55f, 46f)
                close()
            }
        }.build()
        return _Power!!
    }

@Suppress("ObjectPropertyName")
private var _Power: ImageVector? = null
