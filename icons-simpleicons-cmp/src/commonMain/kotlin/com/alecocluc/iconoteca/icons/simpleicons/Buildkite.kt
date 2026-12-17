package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Buildkite: ImageVector
    get() {
        if (_Buildkite != null) {
            return _Buildkite!!
        }
        _Buildkite = ImageVector.Builder(
            name = "Buildkite",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.613f, 8.143f)
                lineToRelative(-7.668f, -3.856f)
                verticalLineToRelative(7.712f)
                lineToRelative(7.668f, -3.855f)
                close()
                moveTo(8.166f, 15.857f)
                verticalLineTo(8.143f)
                lineTo(0.387f, 4.287f)
                verticalLineTo(12f)
                lineToRelative(7.78f, 3.857f)
                close()
                moveTo(0.183f, 3.958f)
                arcToRelative(0.382f, 0.382f, 0f, false, true, 0.377f, -0.017f)
                lineToRelative(7.606f, 3.771f)
                lineToRelative(7.607f, -3.771f)
                arcToRelative(0.386f, 0.386f, 0f, false, true, 0.346f, 0f)
                lineToRelative(7.668f, 3.857f)
                arcToRelative(0.386f, 0.386f, 0f, false, true, 0.213f, 0.345f)
                verticalLineToRelative(7.71f)
                arcToRelative(0.388f, 0.388f, 0f, false, true, -0.213f, 0.346f)
                lineToRelative(-7.668f, 3.86f)
                arcToRelative(0.389f, 0.389f, 0f, false, true, -0.562f, -0.345f)
                verticalLineToRelative(-7.09f)
                lineToRelative(-7.219f, 3.58f)
                arcToRelative(0.392f, 0.392f, 0f, false, true, -0.344f, 0f)
                lineTo(0.215f, 12.346f)
                arcTo(0.387f, 0.387f, 0f, false, true, 0f, 12f)
                verticalLineTo(4.287f)
                arcToRelative(0.385f, 0.385f, 0f, false, true, 0.183f, -0.329f)
                close()
            }
        }.build()
        return _Buildkite!!
    }

@Suppress("ObjectPropertyName")
private var _Buildkite: ImageVector? = null
