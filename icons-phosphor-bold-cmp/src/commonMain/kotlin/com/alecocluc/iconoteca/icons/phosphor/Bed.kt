package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bed: ImageVector
    get() {
        if (_Bed != null) {
            return _Bed!!
        }
        _Bed = ImageVector.Builder(
            name = "Bed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 68f)
                horizontalLineTo(28f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 4f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(180f)
                horizontalLineTo(228f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(112f)
                arcTo(44.05f, 44.05f, 0f, false, false, 208f, 68f)
                close()
                moveTo(92f, 156f)
                horizontalLineTo(28f)
                verticalLineTo(92f)
                horizontalLineTo(92f)
                close()
                moveToRelative(136f, 0f)
                horizontalLineTo(116f)
                verticalLineTo(92f)
                horizontalLineToRelative(92f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                close()
            }
        }.build()
        return _Bed!!
    }

@Suppress("ObjectPropertyName")
private var _Bed: ImageVector? = null
