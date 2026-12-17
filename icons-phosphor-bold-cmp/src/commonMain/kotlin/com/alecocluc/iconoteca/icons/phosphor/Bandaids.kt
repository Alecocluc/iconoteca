package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bandaids: ImageVector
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
            ) {
                moveTo(190.23f, 128f)
                lineToRelative(24.88f, -24.89f)
                arcToRelative(44f, 44f, 0f, true, false, -62.22f, -62.22f)
                lineTo(128f, 65.77f)
                lineTo(103.11f, 40.89f)
                arcToRelative(44f, 44f, 0f, true, false, -62.22f, 62.22f)
                lineTo(65.77f, 128f)
                lineTo(40.89f, 152.89f)
                arcToRelative(44f, 44f, 0f, true, false, 62.22f, 62.22f)
                lineTo(128f, 190.23f)
                lineToRelative(24.89f, 24.88f)
                arcToRelative(44f, 44f, 0f, true, false, 62.22f, -62.22f)
                close()
                moveTo(169.86f, 57.86f)
                horizontalLineToRelative(0f)
                arcToRelative(20f, 20f, 0f, true, true, 28.28f, 28.28f)
                lineTo(173.25f, 111f)
                lineTo(145f, 82.75f)
                close()
                moveTo(156.28f, 128f)
                lineTo(128f, 156.28f)
                lineTo(99.72f, 128f)
                lineTo(128f, 99.72f)
                close()
                moveTo(57.86f, 86.14f)
                arcTo(20f, 20f, 0f, true, true, 86.14f, 57.86f)
                lineTo(111f, 82.75f)
                lineTo(82.75f, 111f)
                close()
                moveToRelative(28.28f, 112f)
                arcToRelative(20f, 20f, 0f, true, true, -28.28f, -28.28f)
                lineTo(82.75f, 145f)
                lineTo(111f, 173.25f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, -28.28f, 0f)
                lineTo(145f, 173.25f)
                lineTo(173.25f, 145f)
                lineToRelative(24.89f, 24.89f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 28.28f)
                close()
            }
        }.build()
        return _Bandaids!!
    }

@Suppress("ObjectPropertyName")
private var _Bandaids: ImageVector? = null
