package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowBendLeftUp: ImageVector
    get() {
        if (_ArrowBendLeftUp != null) {
            return _ArrowBendLeftUp!!
        }
        _ArrowBendLeftUp = ImageVector.Builder(
            name = "ArrowBendLeftUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 80f)
                horizontalLineTo(56f)
                lineToRelative(48f, -48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 216f)
                arcToRelative(88.1f, 88.1f, 0f, false, true, -88f, -88f)
                verticalLineTo(88f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 56f, 88f)
                horizontalLineTo(96f)
                verticalLineToRelative(40f)
                arcTo(104.11f, 104.11f, 0f, false, false, 200f, 232f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(104f, 43.31f)
                lineTo(132.69f, 72f)
                horizontalLineTo(75.31f)
                close()
            }
        }.build()
        return _ArrowBendLeftUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendLeftUp: ImageVector? = null
