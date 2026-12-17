package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BriefcaseMetal: ImageVector
    get() {
        if (_BriefcaseMetal != null) {
            return _BriefcaseMetal!!
        }
        _BriefcaseMetal = ImageVector.Builder(
            name = "BriefcaseMetal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 60f)
                horizontalLineTo(172f)
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(104f)
                arcTo(20f, 20f, 0f, false, false, 84f, 48f)
                verticalLineTo(60f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 72f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 216f, 60f)
                close()
                moveTo(36f, 108f)
                horizontalLineTo(220f)
                verticalLineToRelative(56f)
                horizontalLineTo(36f)
                close()
                moveTo(92f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(60f)
                horizontalLineTo(92f)
                close()
                moveTo(40f, 68f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(28f)
                horizontalLineTo(36f)
                verticalLineTo(72f)
                arcTo(4f, 4f, 0f, false, true, 40f, 68f)
                close()
                moveTo(216f, 204f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(172f)
                horizontalLineTo(220f)
                verticalLineToRelative(28f)
                arcTo(4f, 4f, 0f, false, true, 216f, 204f)
                close()
            }
        }.build()
        return _BriefcaseMetal!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseMetal: ImageVector? = null
