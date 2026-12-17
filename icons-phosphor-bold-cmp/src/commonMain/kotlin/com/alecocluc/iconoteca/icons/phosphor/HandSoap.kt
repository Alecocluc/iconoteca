package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandSoap: ImageVector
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
                moveTo(188f, 97.68f)
                verticalLineTo(92f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, -36f)
                horizontalLineTo(140f)
                verticalLineTo(36f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(12f)
                verticalLineTo(56f)
                horizontalLineTo(104f)
                arcTo(36f, 36f, 0f, false, false, 68f, 92f)
                verticalLineToRelative(5.68f)
                arcTo(44.06f, 44.06f, 0f, false, false, 36f, 140f)
                verticalLineToRelative(76f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(140f)
                arcTo(44.06f, 44.06f, 0f, false, false, 188f, 97.68f)
                close()
                moveTo(104f, 80f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(4f)
                horizontalLineTo(92f)
                verticalLineTo(92f)
                arcTo(12f, 12f, 0f, false, true, 104f, 80f)
                close()
                moveToRelative(92f, 132f)
                horizontalLineTo(60f)
                verticalLineTo(140f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineToRelative(96f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                close()
            }
        }.build()
        return _HandSoap!!
    }

@Suppress("ObjectPropertyName")
private var _HandSoap: ImageVector? = null
