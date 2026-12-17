package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Tabs: ImageVector
    get() {
        if (_Tabs != null) {
            return _Tabs!!
        }
        _Tabs = ImageVector.Builder(
            name = "Tabs",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255.49f, 164.55f)
                horizontalLineToRelative(0f)
                lineToRelative(0f, -0.06f)
                arcToRelative(0.29f, 0.29f, 0f, false, false, 0f, -0.09f)
                lineTo(233.2f, 90.25f)
                arcTo(19.87f, 19.87f, 0f, false, false, 214.05f, 76f)
                horizontalLineTo(204f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(7.07f)
                lineToRelative(16.8f, 56f)
                horizontalLineTo(196.93f)
                lineTo(177.2f, 90.25f)
                arcTo(19.87f, 19.87f, 0f, false, false, 158.05f, 76f)
                horizontalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(7.07f)
                lineToRelative(16.8f, 56f)
                horizontalLineTo(140.93f)
                lineTo(121.2f, 90.25f)
                arcTo(19.87f, 19.87f, 0f, false, false, 102.05f, 76f)
                horizontalLineTo(42f)
                arcTo(19.87f, 19.87f, 0f, false, false, 22.8f, 90.25f)
                lineTo(0.55f, 164.4f)
                arcToRelative(0.29f, 0.29f, 0f, false, false, 0f, 0.09f)
                lineToRelative(0f, 0.06f)
                arcToRelative(5.68f, 5.68f, 0f, false, false, -0.16f, 0.62f)
                arcTo(12f, 12f, 0f, false, false, 12f, 180f)
                horizontalLineTo(244f)
                arcToRelative(12f, 12f, 0f, false, false, 11.49f, -15.45f)
                close()
                moveTo(44.93f, 100f)
                horizontalLineTo(99.07f)
                lineToRelative(16.8f, 56f)
                horizontalLineTo(28.13f)
                close()
            }
        }.build()
        return _Tabs!!
    }

@Suppress("ObjectPropertyName")
private var _Tabs: ImageVector? = null
