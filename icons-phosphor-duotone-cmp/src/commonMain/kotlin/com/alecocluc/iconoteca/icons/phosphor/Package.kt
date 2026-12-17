package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Package: ImageVector
    get() {
        if (_Package != null) {
            return _Package!!
        }
        _Package = ImageVector.Builder(
            name = "Package",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 129.09f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, true, -3.84f, -1f)
                lineToRelative(-88f, -48.18f)
                arcToRelative(8f, 8f, 0f, false, true, -4.16f, -7f)
                verticalLineTo(80.18f)
                arcToRelative(8f, 8f, 0f, false, true, 0.7f, -3.25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.68f, 66.15f)
                lineTo(135.68f, 18f)
                arcToRelative(15.88f, 15.88f, 0f, false, false, -15.36f, 0f)
                lineToRelative(-88f, 48.17f)
                arcToRelative(16f, 16f, 0f, false, false, -8.32f, 14f)
                verticalLineToRelative(95.64f)
                arcToRelative(16f, 16f, 0f, false, false, 8.32f, 14f)
                lineToRelative(88f, 48.17f)
                arcToRelative(15.88f, 15.88f, 0f, false, false, 15.36f, 0f)
                lineToRelative(88f, -48.17f)
                arcToRelative(16f, 16f, 0f, false, false, 8.32f, -14f)
                verticalLineTo(80.18f)
                arcTo(16f, 16f, 0f, false, false, 223.68f, 66.15f)
                close()
                moveTo(128f, 32f)
                lineToRelative(80.34f, 44f)
                lineToRelative(-29.77f, 16.3f)
                lineToRelative(-80.35f, -44f)
                close()
                moveTo(128f, 120f)
                lineTo(47.66f, 76f)
                lineToRelative(33.9f, -18.56f)
                lineToRelative(80.34f, 44f)
                close()
                moveTo(40f, 90f)
                lineToRelative(80f, 43.78f)
                verticalLineToRelative(85.79f)
                lineTo(40f, 175.82f)
                close()
                moveToRelative(176f, 85.78f)
                horizontalLineToRelative(0f)
                lineToRelative(-80f, 43.79f)
                verticalLineTo(133.82f)
                lineToRelative(32f, -17.51f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(107.55f)
                lineTo(216f, 90f)
                verticalLineToRelative(85.77f)
                close()
            }
        }.build()
        return _Package!!
    }

@Suppress("ObjectPropertyName")
private var _Package: ImageVector? = null
