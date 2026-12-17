package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Dna: ImageVector
    get() {
        if (_Dna != null) {
            return _Dna!!
        }
        _Dna = ImageVector.Builder(
            name = "Dna",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 204.5f)
                verticalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(204.5f)
                arcToRelative(59.68f, 59.68f, 0f, false, false, -33.17f, -53.67f)
                lineToRelative(-48.4f, -24.2f)
                arcTo(83.54f, 83.54f, 0f, false, true, 52f, 51.5f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(51.5f)
                arcToRelative(59.68f, 59.68f, 0f, false, false, 33.17f, 53.67f)
                lineToRelative(48.4f, 24.2f)
                arcTo(83.54f, 83.54f, 0f, false, true, 204f, 204.5f)
                close()
                moveToRelative(-52f, -0.5f)
                horizontalLineTo(76f)
                arcToRelative(59.75f, 59.75f, 0f, false, true, 2.34f, -16f)
                horizontalLineToRelative(56.2f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(91.76f)
                curveToRelative(1f, -1.1f, 2f, -2.18f, 3.13f, -3.21f)
                arcToRelative(12f, 12f, 0f, false, false, -16.45f, -17.48f)
                arcTo(84.38f, 84.38f, 0f, false, false, 52f, 204.5f)
                verticalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(192f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(4f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(76f)
                arcToRelative(59.75f, 59.75f, 0f, false, true, -2.34f, 16f)
                horizontalLineTo(121.44f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(42.8f)
                curveToRelative(-1f, 1.1f, -2f, 2.18f, -3.13f, 3.21f)
                arcToRelative(12f, 12f, 0f, false, false, 16.45f, 17.48f)
                arcTo(84.38f, 84.38f, 0f, false, false, 204f, 51.5f)
                verticalLineTo(24f)
                arcTo(12f, 12f, 0f, false, false, 192f, 12f)
                close()
            }
        }.build()
        return _Dna!!
    }

@Suppress("ObjectPropertyName")
private var _Dna: ImageVector? = null
