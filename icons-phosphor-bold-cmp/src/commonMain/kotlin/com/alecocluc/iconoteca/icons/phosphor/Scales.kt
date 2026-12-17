package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Scales: ImageVector
    get() {
        if (_Scales != null) {
            return _Scales!!
        }
        _Scales = ImageVector.Builder(
            name = "Scales",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.14f, 131.54f)
                lineToRelative(-32f, -80f)
                horizontalLineToRelative(0f)
                arcToRelative(12f, 12f, 0f, false, false, -13.73f, -7.25f)
                lineTo(140f, 57f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(62.37f)
                lineTo(53.4f, 76.29f)
                arcToRelative(12f, 12f, 0f, false, false, -8.54f, 7.25f)
                horizontalLineToRelative(0f)
                lineToRelative(0f, 0f)
                verticalLineToRelative(0f)
                lineToRelative(-32f, 79.92f)
                arcTo(12f, 12f, 0f, false, false, 12f, 168f)
                curveToRelative(0f, 12.13f, 6.2f, 22.43f, 17.45f, 29f)
                arcTo(55f, 55f, 0f, false, false, 56f, 204f)
                arcToRelative(55f, 55f, 0f, false, false, 26.55f, -7f)
                curveTo(93.8f, 190.43f, 100f, 180.13f, 100f, 168f)
                arcToRelative(12f, 12f, 0f, false, false, -0.86f, -4.46f)
                lineTo(72.38f, 96.65f)
                lineTo(116f, 87f)
                verticalLineTo(204f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(81.63f)
                lineToRelative(40.42f, -9f)
                lineToRelative(-23.56f, 58.9f)
                arcTo(12f, 12f, 0f, false, false, 156f, 136f)
                curveToRelative(0f, 12.13f, 6.2f, 22.43f, 17.45f, 29f)
                arcToRelative(53.78f, 53.78f, 0f, false, false, 53.1f, 0f)
                curveTo(237.8f, 158.43f, 244f, 148.13f, 244f, 136f)
                arcTo(12f, 12f, 0f, false, false, 243.14f, 131.54f)
                close()
                moveTo(56f, 180f)
                curveToRelative(-3.71f, 0f, -18f, -1.87f, -19.81f, -10.18f)
                lineTo(56f, 120.31f)
                lineToRelative(19.81f, 49.51f)
                curveTo(74f, 178.13f, 59.71f, 180f, 56f, 180f)
                close()
                moveToRelative(144f, -32f)
                curveToRelative(-3.71f, 0f, -18f, -1.87f, -19.81f, -10.18f)
                lineTo(200f, 88.31f)
                lineToRelative(19.81f, 49.51f)
                curveTo(218f, 146.13f, 203.71f, 148f, 200f, 148f)
                close()
            }
        }.build()
        return _Scales!!
    }

@Suppress("ObjectPropertyName")
private var _Scales: ImageVector? = null
