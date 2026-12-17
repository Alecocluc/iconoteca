package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BriefcaseMetal: ImageVector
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
                moveTo(216f, 52f)
                horizontalLineTo(180f)
                verticalLineTo(40f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(104f)
                arcTo(28f, 28f, 0f, false, false, 76f, 40f)
                verticalLineTo(52f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 72f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 216f, 52f)
                close()
                moveTo(44f, 116f)
                horizontalLineTo(212f)
                verticalLineToRelative(40f)
                horizontalLineTo(44f)
                close()
                moveToRelative(56f, -76f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(52f)
                horizontalLineTo(100f)
                close()
                moveTo(212f, 76f)
                verticalLineTo(92f)
                horizontalLineTo(44f)
                verticalLineTo(76f)
                close()
                moveTo(44f, 196f)
                verticalLineTo(180f)
                horizontalLineTo(212f)
                verticalLineToRelative(16f)
                close()
            }
        }.build()
        return _BriefcaseMetal!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseMetal: ImageVector? = null
