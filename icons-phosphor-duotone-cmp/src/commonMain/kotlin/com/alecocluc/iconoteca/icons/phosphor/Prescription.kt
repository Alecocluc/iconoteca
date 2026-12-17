package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Prescription: ImageVector
    get() {
        if (_Prescription != null) {
            return _Prescription!!
        }
        _Prescription = ImageVector.Builder(
            name = "Prescription",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 84f)
                arcToRelative(44f, 44f, 0f, false, true, -44f, 44f)
                horizontalLineTo(72f)
                verticalLineTo(40f)
                horizontalLineToRelative(52f)
                arcTo(44f, 44f, 0f, false, true, 168f, 84f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(183.31f, 188f)
                lineToRelative(22.35f, -22.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(172f, 176.69f)
                lineToRelative(-41.15f, -41.16f)
                arcTo(52f, 52f, 0f, false, false, 124f, 32f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(136f)
                horizontalLineToRelative(28.69f)
                lineToRelative(52f, 52f)
                lineToRelative(-22.35f, 22.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(172f, 199.31f)
                lineToRelative(22.34f, 22.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
                moveTo(80f, 48f)
                horizontalLineToRelative(44f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                horizontalLineTo(80f)
                close()
            }
        }.build()
        return _Prescription!!
    }

@Suppress("ObjectPropertyName")
private var _Prescription: ImageVector? = null
