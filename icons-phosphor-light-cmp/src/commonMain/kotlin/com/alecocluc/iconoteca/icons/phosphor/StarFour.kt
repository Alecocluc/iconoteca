package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.StarFour: ImageVector
    get() {
        if (_StarFour != null) {
            return _StarFour!!
        }
        _StarFour = ImageVector.Builder(
            name = "StarFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.81f, 114.89f)
                lineTo(165.36f, 91.81f)
                arcToRelative(1.94f, 1.94f, 0f, false, true, -1.17f, -1.17f)
                lineTo(141.11f, 27.19f)
                arcToRelative(13.95f, 13.95f, 0f, false, false, -26.22f, 0f)
                lineTo(91.81f, 90.64f)
                arcToRelative(1.94f, 1.94f, 0f, false, true, -1.17f, 1.17f)
                lineTo(27.19f, 114.89f)
                arcToRelative(13.95f, 13.95f, 0f, false, false, 0f, 26.22f)
                lineToRelative(63.45f, 23.08f)
                arcToRelative(1.94f, 1.94f, 0f, false, true, 1.17f, 1.17f)
                lineToRelative(23.08f, 63.45f)
                arcToRelative(13.95f, 13.95f, 0f, false, false, 26.22f, 0f)
                lineToRelative(23.08f, -63.45f)
                horizontalLineToRelative(0f)
                arcToRelative(1.94f, 1.94f, 0f, false, true, 1.17f, -1.17f)
                lineToRelative(63.45f, -23.08f)
                arcToRelative(13.95f, 13.95f, 0f, false, false, 0f, -26.22f)
                close()
                moveToRelative(-4.1f, 15f)
                lineToRelative(-63.45f, 23.07f)
                arcToRelative(14f, 14f, 0f, false, false, -8.35f, 8.35f)
                lineToRelative(-23.07f, 63.45f)
                arcToRelative(2f, 2f, 0f, false, true, -3.68f, 0f)
                lineToRelative(-23.07f, -63.45f)
                arcToRelative(14f, 14f, 0f, false, false, -8.35f, -8.35f)
                lineTo(31.29f, 129.84f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -3.68f)
                lineToRelative(63.45f, -23.07f)
                arcToRelative(14f, 14f, 0f, false, false, 8.35f, -8.35f)
                lineToRelative(23.07f, -63.45f)
                arcToRelative(2f, 2f, 0f, false, true, 3.68f, 0f)
                lineToRelative(23.07f, 63.45f)
                arcToRelative(14f, 14f, 0f, false, false, 8.35f, 8.35f)
                lineToRelative(63.45f, 23.07f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 3.68f)
                close()
            }
        }.build()
        return _StarFour!!
    }

@Suppress("ObjectPropertyName")
private var _StarFour: ImageVector? = null
