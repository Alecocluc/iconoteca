package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Databricks: ImageVector
    get() {
        if (_Databricks != null) {
            return _Databricks!!
        }
        _Databricks = ImageVector.Builder(
            name = "Databricks",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.95f, 14.184f)
                lineTo(12f, 20.403f)
                lineToRelative(9.919f, -5.55f)
                verticalLineToRelative(2.21f)
                lineTo(12f, 22.662f)
                lineToRelative(-10.484f, -5.96f)
                lineToRelative(-0.565f, 0.308f)
                verticalLineToRelative(0.77f)
                lineTo(12f, 24f)
                lineToRelative(11.05f, -6.218f)
                verticalLineToRelative(-4.317f)
                lineToRelative(-0.515f, -0.309f)
                lineTo(12f, 19.118f)
                lineToRelative(-9.867f, -5.653f)
                verticalLineToRelative(-2.21f)
                lineTo(12f, 16.805f)
                lineToRelative(11.05f, -6.218f)
                verticalLineTo(6.32f)
                lineToRelative(-0.515f, -0.308f)
                lineTo(12f, 11.974f)
                lineTo(2.647f, 6.681f)
                lineTo(12f, 1.388f)
                lineToRelative(7.76f, 4.368f)
                lineToRelative(0.668f, -0.411f)
                verticalLineToRelative(-0.566f)
                lineTo(12f, 0f)
                lineTo(0.95f, 6.27f)
                verticalLineToRelative(0.72f)
                lineTo(12f, 13.207f)
                lineToRelative(9.919f, -5.55f)
                verticalLineToRelative(2.26f)
                lineTo(12f, 15.52f)
                lineTo(1.516f, 9.56f)
                lineToRelative(-0.565f, 0.308f)
                close()
            }
        }.build()
        return _Databricks!!
    }

@Suppress("ObjectPropertyName")
private var _Databricks: ImageVector? = null
