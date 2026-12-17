package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Exam: ImageVector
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
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 5.79f, 3.58f)
                lineTo(64f, 204.47f)
                lineToRelative(30.21f, 15.11f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, 0f)
                lineTo(128f, 204.47f)
                lineToRelative(30.21f, 15.11f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, 0f)
                lineTo(192f, 204.47f)
                lineToRelative(30.21f, 15.11f)
                arcTo(4.05f, 4.05f, 0f, false, false, 224f, 220f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveToRelative(4f, 165.53f)
                lineToRelative(-26.21f, -13.11f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                lineTo(160f, 211.53f)
                lineToRelative(-30.21f, -15.11f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                lineTo(96f, 211.53f)
                lineTo(65.79f, 196.42f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                lineTo(36f, 209.53f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(99.58f, 94.21f)
                arcToRelative(4f, 4f, 0f, false, false, -7.16f, 0f)
                lineToRelative(-32f, 64f)
                arcToRelative(4f, 4f, 0f, false, false, 7.16f, 3.58f)
                lineTo(74.47f, 148f)
                horizontalLineToRelative(43.06f)
                lineToRelative(6.89f, 13.79f)
                arcTo(4f, 4f, 0f, false, false, 128f, 164f)
                arcToRelative(4.12f, 4.12f, 0f, false, false, 1.79f, -0.42f)
                arcToRelative(4f, 4f, 0f, false, false, 1.79f, -5.37f)
                close()
                moveTo(78.47f, 140f)
                lineTo(96f, 104.94f)
                lineTo(113.53f, 140f)
                close()
                moveTo(196f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(172f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(132f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(20f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 196f, 128f)
                close()
            }
        }.build()
        return _Exam!!
    }

@Suppress("ObjectPropertyName")
private var _Exam: ImageVector? = null
