package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HandSoap: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 136f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(136f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                horizontalLineToRelative(96f)
                arcTo(32f, 32f, 0f, false, true, 208f, 136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 96.8f)
                verticalLineTo(88f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, -32f)
                horizontalLineTo(136f)
                verticalLineTo(32f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                verticalLineTo(56f)
                horizontalLineTo(104f)
                arcTo(32f, 32f, 0f, false, false, 72f, 88f)
                verticalLineToRelative(8.8f)
                arcTo(40.07f, 40.07f, 0f, false, false, 40f, 136f)
                verticalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                arcTo(40.07f, 40.07f, 0f, false, false, 184f, 96.8f)
                close()
                moveTo(104f, 72f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(8f)
                horizontalLineTo(88f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, true, 104f, 72f)
                close()
                moveToRelative(96f, 144f)
                horizontalLineTo(56f)
                verticalLineTo(136f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, -24f)
                horizontalLineToRelative(96f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                verticalLineToRelative(80f)
                close()
            }
        }.build()
        return _HandSoap!!
    }

@Suppress("ObjectPropertyName")
private var _HandSoap: ImageVector? = null
