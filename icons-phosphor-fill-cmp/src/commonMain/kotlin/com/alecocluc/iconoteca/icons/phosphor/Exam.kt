package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Exam: ImageVector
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
                moveTo(96f, 113.89f)
                lineTo(107.06f, 136f)
                horizontalLineTo(84.94f)
                close()
                moveTo(232f, 56f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -11.58f, 7.16f)
                lineTo(192f, 208.94f)
                lineToRelative(-28.42f, 14.22f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, 0f)
                lineTo(128f, 208.94f)
                lineTo(99.58f, 223.16f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, 0f)
                lineTo(64f, 208.94f)
                lineTo(35.58f, 223.16f)
                arcTo(8f, 8f, 0f, false, true, 24f, 216f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
                moveTo(135.16f, 156.42f)
                lineToRelative(-32f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, -14.32f, 0f)
                lineToRelative(-32f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, 14.32f, 7.16f)
                lineTo(76.94f, 152f)
                horizontalLineToRelative(38.12f)
                lineToRelative(5.78f, 11.58f)
                arcToRelative(8f, 8f, 0f, true, false, 14.32f, -7.16f)
                close()
                moveTo(208f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(184f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(16f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(136f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, false, 208f, 128f)
                close()
            }
        }.build()
        return _Exam!!
    }

@Suppress("ObjectPropertyName")
private var _Exam: ImageVector? = null
