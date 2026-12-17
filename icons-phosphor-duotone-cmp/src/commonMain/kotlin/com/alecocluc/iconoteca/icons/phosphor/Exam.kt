package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Exam: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(216f)
                lineToRelative(-32f, -16f)
                lineToRelative(-32f, 16f)
                lineToRelative(-32f, -16f)
                lineTo(96f, 216f)
                lineTo(64f, 200f)
                lineTo(32f, 216f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 11.58f, 7.16f)
                lineTo(64f, 208.94f)
                lineToRelative(28.42f, 14.22f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, 0f)
                lineTo(128f, 208.94f)
                lineToRelative(28.42f, 14.22f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, 0f)
                lineTo(192f, 208.94f)
                lineToRelative(28.42f, 14.22f)
                arcTo(8f, 8f, 0f, false, false, 232f, 216f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(0f, 163.06f)
                lineToRelative(-20.42f, -10.22f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                lineTo(160f, 207.06f)
                lineToRelative(-28.42f, -14.22f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                lineTo(96f, 207.06f)
                lineTo(67.58f, 192.84f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                lineTo(40f, 203.06f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                close()
                moveTo(60.42f, 167.16f)
                arcToRelative(8f, 8f, 0f, false, false, 10.74f, -3.58f)
                lineTo(76.94f, 152f)
                horizontalLineToRelative(38.12f)
                lineToRelative(5.78f, 11.58f)
                arcToRelative(8f, 8f, 0f, true, false, 14.32f, -7.16f)
                lineToRelative(-32f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, -14.32f, 0f)
                lineToRelative(-32f, 64f)
                arcTo(8f, 8f, 0f, false, false, 60.42f, 167.16f)
                close()
                moveTo(96f, 113.89f)
                lineTo(107.06f, 136f)
                horizontalLineTo(84.94f)
                close()
                moveTo(136f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(16f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(176f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(136f)
                horizontalLineTo(144f)
                arcTo(8f, 8f, 0f, false, true, 136f, 128f)
                close()
            }
        }.build()
        return _Exam!!
    }

@Suppress("ObjectPropertyName")
private var _Exam: ImageVector? = null
