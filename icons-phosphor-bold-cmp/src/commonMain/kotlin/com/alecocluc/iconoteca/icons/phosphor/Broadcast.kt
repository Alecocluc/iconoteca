package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Broadcast: ImageVector
    get() {
        if (_Broadcast != null) {
            return _Broadcast!!
        }
        _Broadcast = ImageVector.Builder(
            name = "Broadcast",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 84f)
                arcToRelative(44f, 44f, 0f, true, false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 128f, 84f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 148f)
                close()
                moveToRelative(77.39f, 12.7f)
                arcTo(83.94f, 83.94f, 0f, false, true, 190.61f, 184f)
                arcToRelative(12f, 12f, 0f, false, true, -17.89f, -16f)
                arcToRelative(59.92f, 59.92f, 0f, false, false, 0f, -80f)
                arcToRelative(12f, 12f, 0f, false, true, 17.89f, -16f)
                arcToRelative(84.07f, 84.07f, 0f, false, true, 14.78f, 88.7f)
                close()
                moveTo(83.28f, 168f)
                arcToRelative(12f, 12f, 0f, false, true, -17.89f, 16f)
                arcToRelative(83.94f, 83.94f, 0f, false, true, 0f, -112f)
                arcTo(12f, 12f, 0f, false, true, 83.28f, 88f)
                arcToRelative(59.92f, 59.92f, 0f, false, false, 0f, 80f)
                close()
                moveTo(252f, 128f)
                arcToRelative(123.63f, 123.63f, 0f, false, true, -35.43f, 86.78f)
                arcTo(12f, 12f, 0f, true, true, 199.43f, 198f)
                arcToRelative(99.88f, 99.88f, 0f, false, false, 0f, -140f)
                arcToRelative(12f, 12f, 0f, false, true, 17.14f, -16.8f)
                arcTo(123.63f, 123.63f, 0f, false, true, 252f, 128f)
                close()
                moveTo(56.57f, 198f)
                arcToRelative(12f, 12f, 0f, false, true, -17.14f, 16.8f)
                arcToRelative(123.89f, 123.89f, 0f, false, true, 0f, -173.56f)
                arcTo(12f, 12f, 0f, false, true, 56.57f, 58f)
                arcToRelative(99.88f, 99.88f, 0f, false, false, 0f, 140f)
                close()
            }
        }.build()
        return _Broadcast!!
    }

@Suppress("ObjectPropertyName")
private var _Broadcast: ImageVector? = null
