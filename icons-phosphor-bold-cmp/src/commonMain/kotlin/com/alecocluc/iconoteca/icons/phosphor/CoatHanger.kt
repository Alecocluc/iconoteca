package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CoatHanger: ImageVector
    get() {
        if (_CoatHanger != null) {
            return _CoatHanger!!
        }
        _CoatHanger = ImageVector.Builder(
            name = "CoatHanger",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 168f)
                lineTo(148f, 96f)
                lineToRelative(19.2f, -14.4f)
                arcTo(12f, 12f, 0f, false, false, 172f, 72f)
                arcToRelative(44f, 44f, 0f, false, false, -87.66f, -5.48f)
                arcToRelative(12f, 12f, 0f, true, false, 23.82f, 3f)
                arcToRelative(20f, 20f, 0f, false, true, 39.09f, -2.92f)
                lineTo(121f, 86.24f)
                curveToRelative(-0.15f, 0.1f, -0.29f, 0.21f, -0.43f, 0.32f)
                lineTo(12f, 168f)
                arcToRelative(20f, 20f, 0f, false, false, 12f, 36f)
                horizontalLineTo(232f)
                arcToRelative(20f, 20f, 0f, false, false, 12f, -36f)
                close()
                moveTo(36f, 180f)
                lineToRelative(92f, -69f)
                lineToRelative(92f, 69f)
                close()
            }
        }.build()
        return _CoatHanger!!
    }

@Suppress("ObjectPropertyName")
private var _CoatHanger: ImageVector? = null
