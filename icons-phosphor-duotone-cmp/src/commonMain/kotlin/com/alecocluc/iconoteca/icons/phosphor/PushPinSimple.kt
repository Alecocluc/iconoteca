package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PushPinSimple: ImageVector
    get() {
        if (_PushPinSimple != null) {
            return _PushPinSimple!!
        }
        _PushPinSimple = ImageVector.Builder(
            name = "PushPinSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 176f)
                horizontalLineTo(56f)
                lineTo(80f, 40f)
                horizontalLineToRelative(96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 168f)
                horizontalLineToRelative(-9.29f)
                lineTo(185.54f, 48f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(6.46f)
                lineTo(49.29f, 168f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(184f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(86.71f, 48f)
                horizontalLineToRelative(82.58f)
                lineToRelative(21.17f, 120f)
                horizontalLineTo(65.54f)
                close()
            }
        }.build()
        return _PushPinSimple!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSimple: ImageVector? = null
