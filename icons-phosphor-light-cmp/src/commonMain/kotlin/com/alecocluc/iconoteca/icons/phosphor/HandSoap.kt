package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandSoap: ImageVector
    get() {
        if (_HandSoap != null) {
            return _HandSoap!!
        }
        _HandSoap = ImageVector.Builder(
            name = "HandSoap",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(182f, 98.48f)
                verticalLineTo(88f)
                arcToRelative(30f, 30f, 0f, false, false, -30f, -30f)
                horizontalLineTo(134f)
                verticalLineTo(30f)
                horizontalLineToRelative(34f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(18f)
                verticalLineTo(58f)
                horizontalLineTo(104f)
                arcTo(30f, 30f, 0f, false, false, 74f, 88f)
                verticalLineTo(98.48f)
                arcTo(38.05f, 38.05f, 0f, false, false, 42f, 136f)
                verticalLineToRelative(80f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(136f)
                arcTo(38.05f, 38.05f, 0f, false, false, 182f, 98.48f)
                close()
                moveTo(104f, 70f)
                horizontalLineToRelative(48f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                verticalLineTo(98f)
                horizontalLineTo(86f)
                verticalLineTo(88f)
                arcTo(18f, 18f, 0f, false, true, 104f, 70f)
                close()
                moveToRelative(98f, 146f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(136f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, -26f)
                horizontalLineToRelative(96f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, 26f)
                close()
            }
        }.build()
        return _HandSoap!!
    }

@Suppress("ObjectPropertyName")
private var _HandSoap: ImageVector? = null
