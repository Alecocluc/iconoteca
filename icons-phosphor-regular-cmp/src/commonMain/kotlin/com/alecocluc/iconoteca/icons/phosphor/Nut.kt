package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Nut: ImageVector
    get() {
        if (_Nut != null) {
            return _Nut!!
        }
        _Nut = ImageVector.Builder(
            name = "Nut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 80f)
                arcToRelative(48f, 48f, 0f, true, false, 48f, 48f)
                arcTo(48.06f, 48.06f, 0f, false, false, 128f, 80f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 160f)
                close()
                moveToRelative(95.68f, -93.85f)
                lineTo(135.68f, 18f)
                arcToRelative(15.88f, 15.88f, 0f, false, false, -15.36f, 0f)
                lineToRelative(-88f, 48.17f)
                arcToRelative(16f, 16f, 0f, false, false, -8.32f, 14f)
                verticalLineToRelative(95.64f)
                arcToRelative(16f, 16f, 0f, false, false, 8.32f, 14f)
                lineToRelative(88f, 48.17f)
                arcToRelative(15.88f, 15.88f, 0f, false, false, 15.36f, 0f)
                lineToRelative(88f, -48.17f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, false, 8.32f, -14f)
                verticalLineTo(80.18f)
                arcTo(16f, 16f, 0f, false, false, 223.68f, 66.15f)
                close()
                moveTo(128f, 224f)
                lineTo(40f, 175.82f)
                verticalLineTo(80.18f)
                lineTo(128f, 32f)
                lineToRelative(88f, 48.17f)
                verticalLineToRelative(95.64f)
                close()
            }
        }.build()
        return _Nut!!
    }

@Suppress("ObjectPropertyName")
private var _Nut: ImageVector? = null
