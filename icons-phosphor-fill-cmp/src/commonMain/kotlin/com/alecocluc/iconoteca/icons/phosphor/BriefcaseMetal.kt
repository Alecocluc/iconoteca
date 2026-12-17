package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BriefcaseMetal: ImageVector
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
                moveTo(28f, 112f)
                horizontalLineTo(228f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(28f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(116f)
                arcTo(4f, 4f, 0f, false, true, 28f, 112f)
                close()
                moveToRelative(-4f, 88f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(180f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(28f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                close()
                moveTo(232f, 72f)
                verticalLineTo(92f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(28f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, true, 40f, 56f)
                horizontalLineTo(80f)
                verticalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, -24f)
                horizontalLineToRelative(48f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(40f)
                arcTo(16f, 16f, 0f, false, true, 232f, 72f)
                close()
                moveTo(160f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(64f)
                close()
            }
        }.build()
        return _BriefcaseMetal!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseMetal: ImageVector? = null
