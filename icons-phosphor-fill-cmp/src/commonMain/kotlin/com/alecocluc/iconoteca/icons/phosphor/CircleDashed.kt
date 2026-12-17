package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CircleDashed: ImageVector
    get() {
        if (_CircleDashed != null) {
            return _CircleDashed!!
        }
        _CircleDashed = ImageVector.Builder(
            name = "CircleDashed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(54.59f, 45f)
                arcToRelative(8f, 8f, 0f, false, true, 11.29f, 0.7f)
                arcToRelative(88f, 88f, 0f, false, true, 17.6f, 30.47f)
                arcToRelative(8f, 8f, 0f, false, true, -15.18f, 5.08f)
                arcToRelative(71.87f, 71.87f, 0f, false, false, -14.4f, -25f)
                arcTo(8f, 8f, 0f, false, true, 182.59f, 69f)
                close()
                moveTo(73.41f, 187.05f)
                arcToRelative(8f, 8f, 0f, false, true, -11.29f, -0.7f)
                arcToRelative(88f, 88f, 0f, false, true, -17.6f, -30.47f)
                arcTo(8f, 8f, 0f, true, true, 59.7f, 150.8f)
                arcToRelative(71.87f, 71.87f, 0f, false, false, 14.4f, 24.95f)
                arcTo(8f, 8f, 0f, false, true, 73.41f, 187.05f)
                close()
                moveToRelative(0.69f, -106.8f)
                arcToRelative(71.87f, 71.87f, 0f, false, false, -14.4f, 25f)
                arcToRelative(8f, 8f, 0f, true, true, -15.18f, -5.08f)
                arcToRelative(88f, 88f, 0f, false, true, 17.6f, -30.47f)
                arcToRelative(8f, 8f, 0f, true, true, 12f, 10.6f)
                close()
                moveToRelative(71.49f, 134f)
                arcToRelative(87.8f, 87.8f, 0f, false, true, -35.18f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 3.18f, -15.68f)
                arcToRelative(72.08f, 72.08f, 0f, false, false, 28.82f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 3.18f, 15.68f)
                close()
                moveToRelative(6.25f, -163f)
                arcTo(8f, 8f, 0f, false, true, 144f, 57.61f)
                arcToRelative(7.89f, 7.89f, 0f, false, true, -1.6f, -0.16f)
                arcToRelative(72.08f, 72.08f, 0f, false, false, -28.82f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -3.18f, -15.68f)
                arcToRelative(87.92f, 87.92f, 0f, false, true, 35.18f, 0f)
                arcTo(8f, 8f, 0f, false, true, 151.84f, 51.2f)
                close()
                moveToRelative(59.64f, 104.68f)
                arcToRelative(88f, 88f, 0f, false, true, -17.6f, 30.47f)
                arcToRelative(8f, 8f, 0f, true, true, -12f, -10.6f)
                arcToRelative(71.87f, 71.87f, 0f, false, false, 14.4f, -24.95f)
                arcToRelative(8f, 8f, 0f, false, true, 15.18f, 5.08f)
                close()
            }
        }.build()
        return _CircleDashed!!
    }

@Suppress("ObjectPropertyName")
private var _CircleDashed: ImageVector? = null
