package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SuitcaseSimple: ImageVector
    get() {
        if (_SuitcaseSimple != null) {
            return _SuitcaseSimple!!
        }
        _SuitcaseSimple = ImageVector.Builder(
            name = "SuitcaseSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 48f)
                horizontalLineTo(180f)
                verticalLineTo(40f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(104f)
                arcTo(28f, 28f, 0f, false, false, 76f, 40f)
                verticalLineToRelative(8f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 68f)
                verticalLineTo(196f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(68f)
                arcTo(20f, 20f, 0f, false, false, 216f, 48f)
                close()
                moveTo(100f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(8f)
                horizontalLineTo(100f)
                close()
                moveTo(212f, 72f)
                verticalLineToRelative(64f)
                horizontalLineTo(44f)
                verticalLineTo(72f)
                close()
                moveTo(44f, 192f)
                verticalLineTo(160f)
                horizontalLineTo(212f)
                verticalLineToRelative(32f)
                close()
            }
        }.build()
        return _SuitcaseSimple!!
    }

@Suppress("ObjectPropertyName")
private var _SuitcaseSimple: ImageVector? = null
