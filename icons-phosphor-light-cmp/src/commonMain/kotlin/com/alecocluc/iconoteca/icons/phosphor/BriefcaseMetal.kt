package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BriefcaseMetal: ImageVector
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
                moveTo(216f, 58f)
                horizontalLineTo(174f)
                verticalLineTo(48f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(104f)
                arcTo(22f, 22f, 0f, false, false, 82f, 48f)
                verticalLineTo(58f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 72f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 216f, 58f)
                close()
                moveTo(38f, 110f)
                horizontalLineTo(218f)
                verticalLineToRelative(52f)
                horizontalLineTo(38f)
                close()
                moveTo(94f, 48f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, -10f)
                horizontalLineToRelative(48f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineTo(58f)
                horizontalLineTo(94f)
                close()
                moveTo(40f, 70f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(98f)
                horizontalLineTo(38f)
                verticalLineTo(72f)
                arcTo(2f, 2f, 0f, false, true, 40f, 70f)
                close()
                moveTo(216f, 202f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(174f)
                horizontalLineTo(218f)
                verticalLineToRelative(26f)
                arcTo(2f, 2f, 0f, false, true, 216f, 202f)
                close()
            }
        }.build()
        return _BriefcaseMetal!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseMetal: ImageVector? = null
