package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Exam: ImageVector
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
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 56f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 17.37f, 10.73f)
                lineTo(64f, 213.42f)
                lineToRelative(26.63f, 13.31f)
                arcToRelative(12f, 12f, 0f, false, false, 10.74f, 0f)
                lineTo(128f, 213.42f)
                lineToRelative(26.63f, 13.31f)
                arcToRelative(12f, 12f, 0f, false, false, 10.74f, 0f)
                lineTo(192f, 213.42f)
                lineToRelative(26.63f, 13.31f)
                arcTo(12f, 12f, 0f, false, false, 236f, 216f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveToRelative(-4f, 160.58f)
                lineToRelative(-14.63f, -7.31f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                lineTo(160f, 202.58f)
                lineToRelative(-26.63f, -13.31f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                lineTo(96f, 202.58f)
                lineTo(69.37f, 189.27f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                lineTo(44f, 196.58f)
                verticalLineTo(60f)
                horizontalLineTo(212f)
                close()
                moveTo(63.19f, 171f)
                arcTo(12f, 12f, 0f, false, false, 79f, 164.81f)
                lineTo(81.1f, 160f)
                horizontalLineToRelative(29.8f)
                lineToRelative(2.11f, 4.81f)
                arcToRelative(12f, 12f, 0f, false, false, 22f, -9.62f)
                lineToRelative(-28f, -64f)
                arcToRelative(12f, 12f, 0f, false, false, -22f, 0f)
                lineToRelative(-28f, 64f)
                arcTo(12f, 12f, 0f, false, false, 63.19f, 171f)
                close()
                moveToRelative(37.21f, -35f)
                horizontalLineTo(91.6f)
                lineTo(96f, 125.94f)
                close()
                moveToRelative(35.6f, -8f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-8f)
                arcTo(12f, 12f, 0f, false, true, 136f, 128f)
                close()
            }
        }.build()
        return _Exam!!
    }

@Suppress("ObjectPropertyName")
private var _Exam: ImageVector? = null
