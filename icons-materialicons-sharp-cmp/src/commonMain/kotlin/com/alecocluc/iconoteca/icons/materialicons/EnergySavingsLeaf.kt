package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.EnergySavingsLeaf: ImageVector
    get() {
        if (_EnergySavingsLeaf != null) {
            return _EnergySavingsLeaf!!
        }
        _EnergySavingsLeaf = ImageVector.Builder(
            name = "EnergySavingsLeaf",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                curveToRelative(-4.8f, 0f, -9f, 3.86f, -9f, 9f)
                curveToRelative(0f, 2.12f, 0.74f, 4.07f, 1.97f, 5.61f)
                lineTo(3f, 19.59f)
                lineTo(4.41f, 21f)
                lineToRelative(1.97f, -1.97f)
                arcTo(9.012f, 9.012f, 0f, false, false, 12f, 21f)
                curveToRelative(2.3f, 0f, 4.61f, -0.88f, 6.36f, -2.64f)
                arcTo(8.95f, 8.95f, 0f, false, false, 21f, 12f)
                verticalLineTo(3f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(-1.5f, 14f)
                lineToRelative(-0.5f, -0.5f)
                lineToRelative(2.5f, -3.5f)
                lineToRelative(-5f, -0.5f)
                lineToRelative(6f, -5.5f)
                lineToRelative(0.5f, 0.5f)
                lineToRelative(-2.5f, 3.5f)
                lineToRelative(5f, 0.5f)
                lineToRelative(-6f, 5.5f)
                close()
            }
        }.build()
        return _EnergySavingsLeaf!!
    }

@Suppress("ObjectPropertyName")
private var _EnergySavingsLeaf: ImageVector? = null
