package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BriefcaseMetal: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 72f)
                verticalLineToRelative(32f)
                horizontalLineTo(32f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 72f)
                close()
                moveTo(32f, 200f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(168f)
                horizontalLineTo(32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 56f)
                horizontalLineTo(176f)
                verticalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(104f)
                arcTo(24f, 24f, 0f, false, false, 80f, 48f)
                verticalLineToRelative(8f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 72f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 216f, 56f)
                close()
                moveTo(40f, 112f)
                horizontalLineTo(216f)
                verticalLineToRelative(48f)
                horizontalLineTo(40f)
                close()
                moveTo(96f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(8f)
                horizontalLineTo(96f)
                close()
                moveTo(216f, 72f)
                verticalLineTo(96f)
                horizontalLineTo(40f)
                verticalLineTo(72f)
                close()
                moveToRelative(0f, 128f)
                horizontalLineTo(40f)
                verticalLineTo(176f)
                horizontalLineTo(216f)
                verticalLineToRelative(24f)
                close()
            }
        }.build()
        return _BriefcaseMetal!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseMetal: ImageVector? = null
