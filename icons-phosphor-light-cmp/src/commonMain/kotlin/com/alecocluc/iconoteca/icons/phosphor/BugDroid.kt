package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BugDroid: ImageVector
    get() {
        if (_BugDroid != null) {
            return _BugDroid!!
        }
        _BugDroid = ImageVector.Builder(
            name = "BugDroid",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(189f, 43.47f)
                lineToRelative(15.22f, -15.23f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineTo(180f, 35.54f)
                arcTo(85.76f, 85.76f, 0f, false, false, 76f, 35.54f)
                lineTo(60.24f, 19.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(67f, 43.47f)
                arcTo(85.7f, 85.7f, 0f, false, false, 42f, 104f)
                verticalLineToRelative(40f)
                arcToRelative(86f, 86f, 0f, false, false, 172f, 0f)
                verticalLineTo(104f)
                arcTo(85.7f, 85.7f, 0f, false, false, 189f, 43.47f)
                close()
                moveTo(128f, 30f)
                arcToRelative(74.09f, 74.09f, 0f, false, true, 74f, 74f)
                verticalLineToRelative(10f)
                horizontalLineTo(54f)
                verticalLineTo(104f)
                arcTo(74.09f, 74.09f, 0f, false, true, 128f, 30f)
                close()
                moveToRelative(0f, 188f)
                arcToRelative(74.09f, 74.09f, 0f, false, true, -74f, -74f)
                verticalLineTo(126f)
                horizontalLineTo(202f)
                verticalLineToRelative(18f)
                arcTo(74.09f, 74.09f, 0f, false, true, 128f, 218f)
                close()
                moveTo(146f, 84f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 146f, 84f)
                close()
                moveTo(90f, 84f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 90f, 84f)
                close()
            }
        }.build()
        return _BugDroid!!
    }

@Suppress("ObjectPropertyName")
private var _BugDroid: ImageVector? = null
