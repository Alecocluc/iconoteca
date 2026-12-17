package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CopySimple: ImageVector
    get() {
        if (_CopySimple != null) {
            return _CopySimple!!
        }
        _CopySimple = ImageVector.Builder(
            name = "CopySimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 72f)
                verticalLineTo(216f)
                horizontalLineTo(40f)
                verticalLineTo(72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 64f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(72f)
                arcTo(8f, 8f, 0f, false, false, 184f, 64f)
                close()
                moveToRelative(-8f, 144f)
                horizontalLineTo(48f)
                verticalLineTo(80f)
                horizontalLineTo(176f)
                close()
                moveTo(224f, 40f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(48f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 40f)
                close()
            }
        }.build()
        return _CopySimple!!
    }

@Suppress("ObjectPropertyName")
private var _CopySimple: ImageVector? = null
