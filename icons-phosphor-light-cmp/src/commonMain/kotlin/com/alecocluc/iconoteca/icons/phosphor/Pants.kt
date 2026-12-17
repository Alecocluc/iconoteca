package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Pants: ImageVector
    get() {
        if (_Pants != null) {
            return _Pants!!
        }
        _Pants = ImageVector.Builder(
            name = "Pants",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.89f, 214.26f)
                lineToRelative(-22f, -176f)
                arcTo(14f, 14f, 0f, false, false, 186f, 26f)
                horizontalLineTo(70f)
                arcTo(14f, 14f, 0f, false, false, 56.11f, 38.26f)
                lineToRelative(-22f, 176f)
                arcTo(14f, 14f, 0f, false, false, 48f, 230f)
                horizontalLineTo(88.69f)
                arcToRelative(14f, 14f, 0f, false, false, 13.57f, -10.56f)
                lineTo(128f, 120f)
                lineToRelative(25.73f, 99.44f)
                arcTo(14f, 14f, 0f, false, false, 167.31f, 230f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 13.89f, -15.74f)
                close()
                moveTo(195.22f, 97.66f)
                arcTo(34.07f, 34.07f, 0f, false, true, 166.54f, 70f)
                horizontalLineToRelative(25.23f)
                close()
                moveTo(70f, 38f)
                horizontalLineTo(186f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 1.75f)
                lineTo(190.27f, 58f)
                horizontalLineTo(65.73f)
                lineTo(68f, 39.75f)
                arcTo(2f, 2f, 0f, false, true, 70f, 38f)
                close()
                moveTo(64.23f, 70f)
                horizontalLineTo(89.46f)
                arcTo(34.07f, 34.07f, 0f, false, true, 60.78f, 97.66f)
                close()
                moveToRelative(26.4f, 146.49f)
                arcTo(2f, 2f, 0f, false, true, 88.69f, 218f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2.25f)
                lineTo(59.25f, 109.87f)
                arcTo(46.07f, 46.07f, 0f, false, false, 101.6f, 70f)
                horizontalLineTo(122f)
                verticalLineTo(95.24f)
                close()
                moveToRelative(118.87f, 0.83f)
                arcToRelative(2f, 2f, 0f, false, true, -1.5f, 0.68f)
                horizontalLineTo(167.31f)
                arcToRelative(2f, 2f, 0f, false, true, -1.95f, -1.56f)
                lineTo(134f, 95.24f)
                verticalLineTo(70f)
                horizontalLineToRelative(20.4f)
                arcToRelative(46.07f, 46.07f, 0f, false, false, 42.35f, 39.87f)
                lineTo(210f, 215.75f)
                arcTo(2f, 2f, 0f, false, true, 209.5f, 217.32f)
                close()
            }
        }.build()
        return _Pants!!
    }

@Suppress("ObjectPropertyName")
private var _Pants: ImageVector? = null
