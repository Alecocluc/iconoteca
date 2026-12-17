package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Pants: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(202.05f, 104f)
                curveToRelative(-0.68f, 0f, -1.36f, 0f, -2.05f, 0f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, -40f)
                horizontalLineTo(96f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                curveToRelative(-0.69f, 0f, -1.37f, 0f, -2f, 0f)
                lineTo(62.06f, 39f)
                arcTo(8f, 8f, 0f, false, true, 70f, 32f)
                horizontalLineTo(186f)
                arcToRelative(8f, 8f, 0f, false, true, 7.94f, 7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.88f, 214f)
                lineToRelative(-22f, -176f)
                arcTo(16f, 16f, 0f, false, false, 186f, 24f)
                horizontalLineTo(70f)
                arcTo(16f, 16f, 0f, false, false, 54.12f, 38f)
                lineToRelative(-22f, 176f)
                arcTo(16f, 16f, 0f, false, false, 48f, 232f)
                horizontalLineTo(88.69f)
                arcToRelative(16f, 16f, 0f, false, false, 15.51f, -12.06f)
                lineToRelative(23.8f, -92f)
                lineToRelative(23.79f, 91.94f)
                arcTo(16f, 16f, 0f, false, false, 167.31f, 232f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 15.88f, -18f)
                close()
                moveTo(192.9f, 95.2f)
                arcTo(32.13f, 32.13f, 0f, false, true, 169f, 72f)
                horizontalLineToRelative(21f)
                close()
                moveTo(186f, 40f)
                lineToRelative(2f, 16f)
                horizontalLineTo(68f)
                lineToRelative(2f, -16f)
                close()
                moveTo(66f, 72f)
                horizontalLineTo(87f)
                arcTo(32.13f, 32.13f, 0f, false, true, 63.1f, 95.2f)
                close()
                moveTo(88.69f, 216f)
                horizontalLineTo(48f)
                lineTo(61f, 111.73f)
                arcTo(48.08f, 48.08f, 0f, false, false, 103.32f, 72f)
                horizontalLineTo(120f)
                verticalLineTo(95f)
                close()
                moveToRelative(78.6f, -0.06f)
                lineTo(136f, 95f)
                verticalLineTo(72f)
                horizontalLineToRelative(16.68f)
                arcTo(48.08f, 48.08f, 0f, false, false, 195f, 111.73f)
                lineTo(208f, 216f)
                close()
            }
        }.build()
        return _Pants!!
    }

@Suppress("ObjectPropertyName")
private var _Pants: ImageVector? = null
