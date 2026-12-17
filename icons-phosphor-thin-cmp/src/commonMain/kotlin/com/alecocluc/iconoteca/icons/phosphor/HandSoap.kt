package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HandSoap: ImageVector
    get() {
        if (_HandSoap != null) {
            return _HandSoap!!
        }
        _HandSoap = ImageVector.Builder(
            name = "HandSoap",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 100.23f)
                verticalLineTo(88f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(132f)
                verticalLineTo(28f)
                horizontalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(20f)
                verticalLineTo(60f)
                horizontalLineTo(104f)
                arcTo(28f, 28f, 0f, false, false, 76f, 88f)
                verticalLineToRelative(12.23f)
                arcTo(36f, 36f, 0f, false, false, 44f, 136f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(136f)
                arcTo(36f, 36f, 0f, false, false, 180f, 100.23f)
                close()
                moveTo(104f, 68f)
                horizontalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineToRelative(12f)
                horizontalLineTo(84f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, true, 104f, 68f)
                close()
                moveTo(204f, 216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(136f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, -28f)
                horizontalLineToRelative(96f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                close()
            }
        }.build()
        return _HandSoap!!
    }

@Suppress("ObjectPropertyName")
private var _HandSoap: ImageVector? = null
