package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Sword: ImageVector
    get() {
        if (_Sword != null) {
            return _Sword!!
        }
        _Sword = ImageVector.Builder(
            name = "Sword",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 34f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -4.76f, 2.34f)
                lineToRelative(-65.39f, 85f)
                lineTo(70.6f, 110.1f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineTo(38.1f, 122.8f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 19.81f)
                horizontalLineToRelative(0f)
                lineTo(59.51f, 164f)
                lineTo(30.1f, 193.42f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 19.8f)
                lineToRelative(12.69f, 12.69f)
                arcToRelative(14f, 14f, 0f, false, false, 19.8f, 0f)
                lineTo(92f, 196.5f)
                lineToRelative(21.4f, 21.4f)
                arcToRelative(14f, 14f, 0f, false, false, 19.8f, 0f)
                lineToRelative(12.7f, -12.69f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -19.81f)
                lineToRelative(-11.25f, -11.25f)
                lineToRelative(85f, -65.39f)
                arcTo(6f, 6f, 0f, false, false, 222f, 104f)
                verticalLineTo(40f)
                arcTo(6f, 6f, 0f, false, false, 216f, 34f)
                close()
                moveTo(54.1f, 217.42f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineTo(38.59f, 204.73f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.82f)
                lineTo(68f, 172.5f)
                lineTo(83.51f, 188f)
                close()
                moveToRelative(83.31f, -20.7f)
                lineToRelative(-12.69f, 12.7f)
                arcToRelative(2f, 2f, 0f, false, true, -2.84f, 0f)
                lineToRelative(-75.29f, -75.3f)
                horizontalLineToRelative(0f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineToRelative(12.69f, -12.7f)
                arcToRelative(2f, 2f, 0f, false, true, 2.84f, 0f)
                lineToRelative(75.29f, 75.3f)
                arcTo(2f, 2f, 0f, false, true, 137.41f, 196.72f)
                close()
                moveTo(210f, 101.05f)
                lineTo(126.09f, 165.6f)
                lineTo(112.49f, 152f)
                lineToRelative(51.75f, -51.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineTo(104f, 143.51f)
                lineToRelative(-13.6f, -13.6f)
                lineTo(155f, 46f)
                horizontalLineTo(210f)
                close()
            }
        }.build()
        return _Sword!!
    }

@Suppress("ObjectPropertyName")
private var _Sword: ImageVector? = null
