package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Vault: ImageVector
    get() {
        if (_Vault != null) {
            return _Vault!!
        }
        _Vault = ImageVector.Builder(
            name = "Vault",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(52f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(212f)
                horizontalLineTo(180f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(212f)
                horizontalLineToRelative(12f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveTo(44f, 188f)
                verticalLineTo(60f)
                horizontalLineTo(212f)
                verticalLineToRelative(56f)
                horizontalLineTo(190.32f)
                arcToRelative(44f, 44f, 0f, true, false, 0f, 24f)
                horizontalLineTo(212f)
                verticalLineToRelative(48f)
                close()
                moveToRelative(124f, -60f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 168f, 128f)
                close()
            }
        }.build()
        return _Vault!!
    }

@Suppress("ObjectPropertyName")
private var _Vault: ImageVector? = null
