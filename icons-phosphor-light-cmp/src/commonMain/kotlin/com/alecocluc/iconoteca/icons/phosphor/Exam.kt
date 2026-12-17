package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Exam: ImageVector
    get() {
        if (_Exam != null) {
            return _Exam!!
        }
        _Exam = ImageVector.Builder(
            name = "Exam",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 8.68f, 5.37f)
                lineTo(64f, 206.71f)
                lineToRelative(29.32f, 14.66f)
                arcToRelative(6f, 6f, 0f, false, false, 5.36f, 0f)
                lineTo(128f, 206.71f)
                lineToRelative(29.32f, 14.66f)
                arcToRelative(6f, 6f, 0f, false, false, 5.36f, 0f)
                lineTo(192f, 206.71f)
                lineToRelative(29.32f, 14.66f)
                arcTo(6f, 6f, 0f, false, false, 224f, 222f)
                arcToRelative(5.93f, 5.93f, 0f, false, false, 3.15f, -0.9f)
                arcTo(6f, 6f, 0f, false, false, 230f, 216f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveToRelative(2f, 164.29f)
                lineToRelative(-23.32f, -11.66f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                lineTo(160f, 209.29f)
                lineToRelative(-29.32f, -14.66f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                lineTo(96f, 209.29f)
                lineTo(66.68f, 194.63f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                lineTo(38f, 206.29f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-116.63f, -113f)
                arcToRelative(6f, 6f, 0f, false, false, -10.74f, 0f)
                lineToRelative(-32f, 64f)
                arcToRelative(6f, 6f, 0f, true, false, 10.74f, 5.36f)
                lineTo(75.71f, 150f)
                horizontalLineToRelative(40.58f)
                lineToRelative(6.34f, 12.68f)
                arcToRelative(6f, 6f, 0f, true, false, 10.74f, -5.36f)
                close()
                moveTo(81.71f, 138f)
                lineTo(96f, 109.42f)
                lineTo(110.29f, 138f)
                close()
                moveTo(198f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(174f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(134f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(18f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                arcTo(6f, 6f, 0f, false, true, 198f, 128f)
                close()
            }
        }.build()
        return _Exam!!
    }

@Suppress("ObjectPropertyName")
private var _Exam: ImageVector? = null
