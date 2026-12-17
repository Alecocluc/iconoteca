package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Translate: ImageVector
    get() {
        if (_Translate != null) {
            return _Translate!!
        }
        _Translate = ImageVector.Builder(
            name = "Translate",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242.73f, 210.63f)
                lineToRelative(-56f, -112f)
                arcToRelative(12f, 12f, 0f, false, false, -21.46f, 0f)
                lineToRelative(-20.52f, 41f)
                arcTo(84.2f, 84.2f, 0f, false, true, 106f, 126.22f)
                arcTo(107.48f, 107.48f, 0f, false, false, 131.33f, 68f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(100f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(83.13f)
                arcTo(83.69f, 83.69f, 0f, false, true, 88f, 110.35f)
                arcTo(84f, 84f, 0f, false, true, 75.6f, 91f)
                arcToRelative(12f, 12f, 0f, true, false, -21.81f, 10f)
                arcTo(107.55f, 107.55f, 0f, false, false, 70f, 126.24f)
                arcTo(83.54f, 83.54f, 0f, false, true, 24f, 140f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(107.47f, 107.47f, 0f, false, false, 64f, -21.07f)
                arcToRelative(108.4f, 108.4f, 0f, false, false, 45.39f, 19.44f)
                lineToRelative(-24.13f, 48.26f)
                arcToRelative(12f, 12f, 0f, true, false, 21.46f, 10.73f)
                lineTo(143.41f, 196f)
                horizontalLineToRelative(65.17f)
                lineToRelative(12.68f, 25.36f)
                arcToRelative(12f, 12f, 0f, true, false, 21.47f, -10.73f)
                close()
                moveTo(155.41f, 172f)
                lineTo(176f, 130.83f)
                lineTo(196.58f, 172f)
                close()
            }
        }.build()
        return _Translate!!
    }

@Suppress("ObjectPropertyName")
private var _Translate: ImageVector? = null
