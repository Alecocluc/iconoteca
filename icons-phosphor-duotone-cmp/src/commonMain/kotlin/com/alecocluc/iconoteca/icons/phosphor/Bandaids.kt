package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bandaids: ImageVector
    get() {
        if (_Bandaids != null) {
            return _Bandaids!!
        }
        _Bandaids = ImageVector.Builder(
            name = "Bandaids",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(206.63f, 94.63f)
                lineTo(173.25f, 128f)
                lineTo(128f, 82.75f)
                lineToRelative(33.37f, -33.38f)
                arcToRelative(32f, 32f, 0f, false, true, 45.26f, 45.26f)
                close()
                moveTo(49.37f, 161.37f)
                arcToRelative(32f, 32f, 0f, false, false, 45.26f, 45.26f)
                lineTo(128f, 173.25f)
                lineTo(82.75f, 128f)
                close()
                moveTo(82.75f, 128f)
                lineTo(128f, 82.75f)
                lineTo(94.63f, 49.37f)
                arcTo(32f, 32f, 0f, false, false, 49.37f, 94.63f)
                close()
                moveToRelative(90.5f, 0f)
                lineTo(128f, 173.25f)
                lineToRelative(33.37f, 33.38f)
                arcToRelative(32f, 32f, 0f, false, false, 45.26f, -45.26f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184.57f, 128f)
                lineToRelative(27.71f, -27.72f)
                arcToRelative(40f, 40f, 0f, true, false, -56.56f, -56.56f)
                lineTo(128f, 71.43f)
                lineTo(100.28f, 43.72f)
                arcToRelative(40f, 40f, 0f, true, false, -56.56f, 56.56f)
                lineTo(71.43f, 128f)
                lineTo(43.72f, 155.72f)
                arcToRelative(40f, 40f, 0f, true, false, 56.56f, 56.56f)
                lineTo(128f, 184.57f)
                lineToRelative(27.72f, 27.71f)
                arcToRelative(40f, 40f, 0f, true, false, 56.56f, -56.56f)
                close()
                moveTo(167f, 55f)
                arcTo(24f, 24f, 0f, true, true, 201f, 89f)
                lineToRelative(-27.72f, 27.72f)
                lineTo(139.31f, 82.75f)
                close()
                moveToRelative(-5.09f, 73f)
                lineTo(128f, 161.94f)
                lineTo(94.06f, 128f)
                lineTo(128f, 94.06f)
                close()
                moveTo(55f, 89f)
                horizontalLineToRelative(0f)
                arcTo(24f, 24f, 0f, true, true, 89f, 55f)
                lineToRelative(27.72f, 27.72f)
                lineTo(82.75f, 116.69f)
                close()
                moveTo(89f, 201f)
                arcTo(24f, 24f, 0f, true, true, 55f, 167f)
                lineToRelative(27.72f, -27.72f)
                lineToRelative(33.94f, 33.94f)
                close()
                moveToRelative(112f, 0f)
                arcTo(24f, 24f, 0f, false, true, 167f, 201f)
                lineToRelative(-27.72f, -27.72f)
                lineToRelative(33.94f, -33.94f)
                lineTo(201f, 167f)
                arcTo(24f, 24f, 0f, false, true, 201f, 201f)
                close()
                moveToRelative(-85f, -73f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 128f)
                close()
            }
        }.build()
        return _Bandaids!!
    }

@Suppress("ObjectPropertyName")
private var _Bandaids: ImageVector? = null
