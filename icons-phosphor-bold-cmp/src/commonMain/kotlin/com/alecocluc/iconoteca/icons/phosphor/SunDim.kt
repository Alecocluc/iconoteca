package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SunDim: ImageVector
    get() {
        if (_SunDim != null) {
            return _SunDim!!
        }
        _SunDim = ImageVector.Builder(
            name = "SunDim",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116f, 36f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(80f, 92f)
                arcToRelative(68f, 68f, 0f, true, true, -68f, -68f)
                arcTo(68.07f, 68.07f, 0f, false, true, 196f, 128f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(44f, 44f, 0f, true, false, -44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 172f, 128f)
                close()
                moveTo(51.51f, 68.49f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, -17f)
                lineToRelative(-4f, -4f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                close()
                moveToRelative(0f, 119f)
                lineToRelative(-4f, 4f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(4f, -4f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, -17f)
                close()
                moveTo(196f, 72f)
                arcToRelative(12f, 12f, 0f, false, false, 8.49f, -3.51f)
                lineToRelative(4f, -4f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineToRelative(-4f, 4f)
                arcTo(12f, 12f, 0f, false, false, 196f, 72f)
                close()
                moveToRelative(8.49f, 115.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineToRelative(4f, 4f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
                moveTo(48f, 128f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                arcTo(12f, 12f, 0f, false, false, 48f, 128f)
                close()
                moveToRelative(80f, 80f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                arcTo(12f, 12f, 0f, false, false, 128f, 208f)
                close()
                moveToRelative(96f, -92f)
                horizontalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _SunDim!!
    }

@Suppress("ObjectPropertyName")
private var _SunDim: ImageVector? = null
