package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kaniko: ImageVector
    get() {
        if (_Kaniko != null) {
            return _Kaniko!!
        }
        _Kaniko = ImageVector.Builder(
            name = "Kaniko",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.783f, 0f)
                horizontalLineToRelative(18.434f)
                curveToRelative(1.352f, 0f, 2.478f, 0.963f, 2.73f, 2.24f)
                arcToRelative(17.127f, 17.127f, 0f, false, true, -3.2f, 4.42f)
                arcToRelative(16.918f, 16.918f, 0f, false, true, -8.399f, 4.605f)
                verticalLineTo(3.304f)
                horizontalLineToRelative(-0.696f)
                verticalLineTo(11.4f)
                curveToRelative(-0.976f, 0.169f, -1.965f, 0.253f, -2.956f, 0.252f)
                verticalLineToRelative(0.696f)
                curveToRelative(1.011f, 0f, 1.998f, 0.086f, 2.956f, 0.252f)
                verticalLineToRelative(8.096f)
                horizontalLineToRelative(0.696f)
                verticalLineToRelative(-7.961f)
                arcToRelative(16.918f, 16.918f, 0f, false, true, 8.399f, 4.605f)
                arcToRelative(17.127f, 17.127f, 0f, false, true, 3.2f, 4.42f)
                arcToRelative(2.783f, 2.783f, 0f, false, true, -2.73f, 2.24f)
                horizontalLineTo(2.783f)
                arcTo(2.783f, 2.783f, 0f, false, true, 0f, 21.217f)
                verticalLineTo(2.783f)
                arcTo(2.783f, 2.783f, 0f, false, true, 2.783f, 0f)
                close()
                moveToRelative(18.456f, 7.152f)
                arcTo(17.712f, 17.712f, 0f, false, false, 24f, 3.572f)
                verticalLineToRelative(16.856f)
                arcToRelative(17.712f, 17.712f, 0f, false, false, -2.761f, -3.58f)
                arcToRelative(17.802f, 17.802f, 0f, false, false, -8.891f, -4.815f)
                verticalLineToRelative(-0.066f)
                arcToRelative(17.802f, 17.802f, 0f, false, false, 8.891f, -4.815f)
                close()
            }
        }.build()
        return _Kaniko!!
    }

@Suppress("ObjectPropertyName")
private var _Kaniko: ImageVector? = null
