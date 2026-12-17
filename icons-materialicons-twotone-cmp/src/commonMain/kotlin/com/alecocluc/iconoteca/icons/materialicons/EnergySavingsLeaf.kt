package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.EnergySavingsLeaf: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(7.1f, 7.01f)
                curveTo(5.74f, 8.32f, 5f, 10.1f, 5f, 12f)
                curveToRelative(0f, 3.86f, 3.14f, 7f, 7f, 7f)
                curveToRelative(1.87f, 0f, 3.63f, -0.73f, 4.95f, -2.05f)
                arcTo(6.96f, 6.96f, 0f, false, false, 19f, 12f)
                verticalLineTo(5f)
                horizontalLineToRelative(-7f)
                curveToRelative(-1.84f, 0f, -3.58f, 0.71f, -4.9f, 2.01f)
                close()
                moveToRelative(6.78f, 0.11f)
                curveToRelative(0.14f, 0.14f, 0.16f, 0.36f, 0.04f, 0.52f)
                lineToRelative(-2.44f, 3.33f)
                lineToRelative(4.05f, 0.4f)
                curveToRelative(0.44f, 0.04f, 0.63f, 0.59f, 0.3f, 0.89f)
                lineToRelative(-5.16f, 4.63f)
                curveToRelative(-0.16f, 0.15f, -0.41f, 0.14f, -0.56f, -0.01f)
                arcToRelative(0.397f, 0.397f, 0f, false, true, -0.04f, -0.52f)
                lineToRelative(2.44f, -3.33f)
                lineToRelative(-4.05f, -0.4f)
                arcToRelative(0.514f, 0.514f, 0f, false, true, -0.3f, -0.89f)
                lineToRelative(5.16f, -4.63f)
                curveToRelative(0.16f, -0.15f, 0.41f, -0.14f, 0.56f, 0.01f)
                close()
            }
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
                moveToRelative(7f, 9f)
                curveToRelative(0f, 1.87f, -0.73f, 3.63f, -2.05f, 4.95f)
                arcTo(6.96f, 6.96f, 0f, false, true, 12f, 19f)
                curveToRelative(-3.86f, 0f, -7f, -3.14f, -7f, -7f)
                curveToRelative(0f, -1.9f, 0.74f, -3.68f, 2.1f, -4.99f)
                arcTo(6.94f, 6.94f, 0f, false, true, 12f, 5f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.46f, 12.63f)
                lineToRelative(4.05f, 0.4f)
                lineToRelative(-2.44f, 3.33f)
                curveToRelative(-0.11f, 0.16f, -0.1f, 0.38f, 0.04f, 0.52f)
                curveToRelative(0.15f, 0.15f, 0.4f, 0.16f, 0.56f, 0.01f)
                lineToRelative(5.16f, -4.63f)
                curveToRelative(0.33f, -0.3f, 0.15f, -0.85f, -0.3f, -0.89f)
                lineToRelative(-4.05f, -0.4f)
                lineToRelative(2.44f, -3.33f)
                curveToRelative(0.11f, -0.16f, 0.1f, -0.38f, -0.04f, -0.52f)
                arcToRelative(0.405f, 0.405f, 0f, false, false, -0.56f, -0.01f)
                lineToRelative(-5.16f, 4.63f)
                curveToRelative(-0.32f, 0.3f, -0.14f, 0.85f, 0.3f, 0.89f)
                close()
            }
        }.build()
        return _EnergySavingsLeaf!!
    }

@Suppress("ObjectPropertyName")
private var _EnergySavingsLeaf: ImageVector? = null
