package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandWaving: ImageVector
    get() {
        if (_HandWaving != null) {
            return _HandWaving!!
        }
        _HandWaving = ImageVector.Builder(
            name = "HandWaving",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(186.2f, 30.45f)
                arcToRelative(6f, 6f, 0f, false, true, 7.35f, -4.24f)
                curveToRelative(15.39f, 4.12f, 28f, 13.64f, 35.65f, 26.79f)
                arcToRelative(6f, 6f, 0f, false, true, -10.4f, 6f)
                curveToRelative(-6f, -10.38f, -16.06f, -17.91f, -28.35f, -21.2f)
                arcTo(6f, 6f, 0f, false, true, 186.2f, 30.45f)
                close()
                moveTo(78.34f, 227.29f)
                curveTo(68.75f, 219.73f, 60.76f, 210.11f, 53.2f, 197f)
                arcToRelative(6f, 6f, 0f, false, false, -10.4f, 6f)
                curveToRelative(8.36f, 14.47f, 17.29f, 25.18f, 28.11f, 33.71f)
                arcToRelative(6f, 6f, 0f, true, false, 7.43f, -9.42f)
                close()
                moveToRelative(148.72f, -61f)
                arcTo(86.12f, 86.12f, 0f, false, true, 144.13f, 230f)
                arcToRelative(86.71f, 86.71f, 0f, false, true, -22.4f, -3f)
                arcTo(85.45f, 85.45f, 0f, false, true, 69.51f, 187f)
                lineToRelative(-38f, -65.82f)
                arcToRelative(26f, 26f, 0f, false, true, 23.68f, -39f)
                lineToRelative(-5f, -8.73f)
                arcTo(26f, 26f, 0f, false, true, 91.92f, 43f)
                arcToRelative(26f, 26f, 0f, false, true, 45.9f, -1.67f)
                lineToRelative(17.05f, 29.52f)
                arcToRelative(26f, 26f, 0f, false, true, 45.59f, -1f)
                lineToRelative(18f, 31.18f)
                arcTo(85.45f, 85.45f, 0f, false, true, 227.06f, 166.25f)
                close()
                moveToRelative(-19f, -59.26f)
                lineToRelative(-18f, -31.18f)
                arcToRelative(14f, 14f, 0f, true, false, -24.25f, 14f)
                lineToRelative(10f, 17.32f)
                arcToRelative(6f, 6f, 0f, false, true, -2.19f, 8.2f)
                arcToRelative(34f, 34f, 0f, false, false, -12.45f, 46.44f)
                arcToRelative(6f, 6f, 0f, true, true, -10.39f, 6f)
                arcToRelative(46.08f, 46.08f, 0f, false, true, 11.84f, -59.5f)
                lineToRelative(-35.2f, -61f)
                arcToRelative(14f, 14f, 0f, false, false, -24.25f, 14f)
                lineToRelative(26f, 45f)
                arcToRelative(6f, 6f, 0f, true, true, -10.39f, 6f)
                lineToRelative(-34f, -58.89f)
                arcToRelative(14f, 14f, 0f, true, false, -24.25f, 14f)
                lineToRelative(38f, 65.81f)
                arcToRelative(6f, 6f, 0f, true, true, -10.39f, 6f)
                lineToRelative(-22f, -38.1f)
                arcToRelative(14f, 14f, 0f, true, false, -24.25f, 14f)
                lineTo(79.9f, 181f)
                arcToRelative(74f, 74f, 0f, false, false, 128.17f, -74f)
                close()
            }
        }.build()
        return _HandWaving!!
    }

@Suppress("ObjectPropertyName")
private var _HandWaving: ImageVector? = null
